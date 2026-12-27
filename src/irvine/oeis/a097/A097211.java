package irvine.oeis.a097;

import irvine.oeis.a025.A025487;
import irvine.oeis.transform.LcmSubsetCounts;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A097211 a(n) = the number of sets of distinct positive integers with a least common multiple of A025487(n), i.e., A076078(A025487(n)).
 * @author Gregory Morse
 */
public class A097211 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A097211() {
    super(1, new A025487(), LcmSubsetCounts::lcmCount);
  }
}
