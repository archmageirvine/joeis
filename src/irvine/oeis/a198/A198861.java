package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.oeis.a063.A063723;

/**
 * A198861 The number of ways to paint the faces of the five Platonic solids using exactly n colors where n is the number of faces of each solid.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A198861 extends A063723 {

  /** Construct the sequence. */
  public A198861() {
    super((p, q) -> Functions.FACTORIAL.l(2 * edges(p, q) / p) / (2 * edges(p, q)));
  }
}
