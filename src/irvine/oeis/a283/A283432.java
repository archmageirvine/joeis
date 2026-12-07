package irvine.oeis.a283;

import irvine.oeis.RectangularGridReflection.Colors;

/**
 * A283432 Triangle read by rows: T(n,m) is the number of pattern classes in the (n,m)-rectangular grid with 3 colors and n&gt;=m, two patterns are in the same class if one of them can be obtained by a reflection or 180-degree rotation of the other.
 * @author Gregory Morse
 */
public class A283432 extends Colors {

  /** Construct the sequence. */
  public A283432() {
    super(3);
  }
}
