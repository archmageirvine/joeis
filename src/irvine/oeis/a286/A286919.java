package irvine.oeis.a286;

import irvine.oeis.RectangularGridReflection.Colors;

/**
 * A286919 Triangle read by rows: T(n,m) is the number of pattern classes in the (n,m)-rectangular grid with 8 colors and n&gt;=m, two patterns are in the same class if one of them can be obtained by a reflection or 180-degree rotation of the other.
 * @author Gregory Morse
 */
public class A286919 extends Colors {

  /** Construct the sequence. */
  public A286919() {
    super(8);
  }
}
