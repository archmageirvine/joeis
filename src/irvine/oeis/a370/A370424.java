package irvine.oeis.a370;

import irvine.oeis.a001.A001147;
import irvine.oeis.cons.RapidProductExpansion;

/**
 * A370424 Decimal expansion of Product_{k&gt;=2} (1 - 1/(2*k-1)!!).
 * @author Gregory Morse
 */
public class A370424 extends RapidProductExpansion {

  /** Construct the sequence. */
  public A370424() {
    super(0, reciprocalSequence(() -> new A001147().skip(2), k -> true, 1));
  }
}
