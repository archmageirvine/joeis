package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370467 Decimal expansion of Product_{k&gt;=2} (1 - 1/k^k).
 * @author Gregory Morse
 */
public class A370467 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370467() {
    super(0, reciprocals(k -> Z.valueOf(k).pow(k), 2, k -> true, 1));
  }
}
