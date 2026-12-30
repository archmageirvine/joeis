package irvine.oeis.a046;

import irvine.math.graph.Graph;
import irvine.math.graph.Quasiorders;
import irvine.math.z.Z;

/**
 * A046905 Number of posets with n points with property that there is no nonsingleton proper subset T for which x not in T implies x&lt;T or x&gt;T or x incomparable with every element of T.
 * @author Gregory Morse
 */
public class A046905 extends A046904 {

  @Override
  protected Z weight(final Graph g) {
    return Quasiorders.labelings(g);
  }
}
