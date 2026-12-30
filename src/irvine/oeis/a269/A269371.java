package irvine.oeis.a269;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a213.A213719;

/**
 * A269371 Least monotonic left inverse of A179016.
 * @author Gregory Morse
 */
public class A269371 extends PartialSumSequence {

  /** Construct the sequence. */
  public A269371() {
    super(0, new PrependSequence(0, new A213719().skip(1), 0));
  }
}
