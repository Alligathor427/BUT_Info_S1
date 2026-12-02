from flask import Flask, request, render_template, redirect, flash
import datetime

from pip._internal.commands import show

app = Flask(__name__)
app.secret_key = 'une cle(token) : grain de sel(any random string)'
app.config["TEMPLATES_AUTO_RELOAD"] = True

# page de base
@app.route('/')

# petite table
@app.route('/type-pneu-velo/show')
def show_type_pneu_velo():
    return render_template('type_pneu_velo/show_type_pneu_velo.html', types=typePneuVelo)

# grande table
@app.route('/pneu-velo/show')
def show_pneu_velo():
    return render_template('pneu_velo/show_pneu_velo.html', pneus=pneuVelo, types=typePneuVelo)



# methodes get et post

@app.route('/type-pneu-velo/add')
def add_type_pneu_velo():
    return render_template('type_pneu_velo/add_type_pneu_velo.html')

@app.route('/type-pneu-velo/add', methods=['POST'])
def valid_add_type_pneu_velo():
    libelleType = request.form.get('libelleType')
    flash(f"Ajout type_pneu_velo : libelleType={libelleType}")
    return redirect('/type-pneu-velo/show')


# gros tab get et post
@app.route('/pneu-velo/add')
def add_pneu_velo():
    return render_template('pneu_velo/add_pneu_velo.html', types=typePneuVelo)


# Route POST : traite la soumission
@app.route('/pneu-velo/add', methods=['POST'])
def valid_add_pneu_velo():
    nomPneu = request.form.get('nomPneu')
    typePneu_id = request.form.get('typePneu_id')
    fabricant = request.form.get('fabricant')
    modelePneu = request.form.get('modelePneu')
    largeurPneu = request.form.get('largeurPneu')
    diametreJante = request.form.get('diametreJante')
    dimension = request.form.get('dimension')
    dateCreation = request.form.get('dateCreation')
    prixPneu = request.form.get('prixPneu')
    image = request.form.get('image')

    flash(
        f"Ajout pneu_velo : nomPneu={nomPneu}, typePneu_id={typePneu_id}, fabricant={fabricant}, modelePneu={modelePneu}, largeurPneu={largeurPneu}, diametreJante={diametreJante}, dimension={dimension}, dateCreation={dateCreation}, prixPneu={prixPneu}, image={image}")
    return redirect('/pneu-velo/show')



# fct moidif  et suppr

# Suppression petite table
@app.route('/type-pneu-velo/delete')
def delete_type_pneu_velo():
    id_del = request.args.get('id')
    flash(f"Suppression type_pneu_velo : id={id_del}")
    return redirect('/type-pneu-velo/show')

# Suppression grosse table
@app.route('/pneu-velo/delete')
def delete_pneu_velo():
    id_del = request.args.get('id')
    flash(f"Suppression pneu_velo : id={id_del}")
    return redirect('/pneu-velo/show')


# --- MODIFICATION PETITE TABLE ---

@app.route('/type-pneu-velo/edit')
def edit_type_pneu_velo():
    id_edit = request.args.get('id')
    return render_template('type_pneu_velo/edit_type_pneu_velo.html', id=id_edit, types=typePneuVelo)


@app.route('/type-pneu-velo/edit', methods=['POST'])
def valid_edit_type_pneu_velo():
    id_item = request.form.get('id')
    libelleType = request.form.get('libelleType')
    flash(f"Modification type_pneu_velo : libelleType={libelleType}, id={id_item}")
    return redirect('/type-pneu-velo/show')


# --- MODIFICATION GROSSE TABLE ---

@app.route('/pneu-velo/edit')
def edit_pneu_velo():
    id_edit = request.args.get('id')
    return render_template('pneu_velo/edit_pneu_velo.html', id=id_edit, pneus=pneuVelo, types=typePneuVelo)


@app.route('/pneu-velo/edit', methods=['POST'])
def valid_edit_pneu_velo():
    id_item = request.form.get('id')
    nomPneu = request.form.get('nomPneu')
    typePneu_id = request.form.get('typePneu_id')
    fabricant = request.form.get('fabricant')
    modelePneu = request.form.get('modelePneu')
    largeurPneu = request.form.get('largeurPneu')
    diametreJante = request.form.get('diametreJante')
    dimension = request.form.get('dimension')
    dateCreation = request.form.get('dateCreation')
    prixPneu = request.form.get('prixPneu')
    image = request.form.get('image')

    flash(
        f"Modification pneu_velo : nomPneu={nomPneu}, typePneu_id={typePneu_id}, fabricant={fabricant}, modelePneu={modelePneu}, largeurPneu={largeurPneu}, diametreJante={diametreJante}, dimension={dimension}, dateCreation={dateCreation}, prixPneu={prixPneu}, image={image}, id={id_item}")
    return redirect('/pneu-velo/show')

# filtre
@app.route('/pneu-velo/filtre')
def filtre_pneu_velo():
    return render_template('pneu_velo/front_pneu_velo_filtre_show.html', pneus=pneuVelo, types=typePneuVelo)