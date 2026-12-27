package irvine.oeis.a296;

import irvine.math.graph.GraphFactory;

/**
 * A296914 List of coefficients of chromatic polynomial of the cubical graph Q_3, highest order terms first.
 * @author Georg Fischer, Gregory Morse
 */
public class A296914 extends A296912 {

  /** Construct the sequence. */
  public A296914() {
    super(GraphFactory.hypercube(3), 0, false);
  }
}
