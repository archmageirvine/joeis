package irvine.oeis.a046;

import irvine.math.graph.Graph;
import irvine.math.graph.Quasiorders;

/**
 * A046909 Number of isomorphism classes of connected irreducible quasiorders with n labeled points.
 * @author Gregory Morse
 */
public class A046909 extends A046911 {

  @Override
  protected boolean accept(final Graph g) {
    return super.accept(g) && Quasiorders.isConnected(g);
  }
}
