package irvine.oeis.a308;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A308610 Numbers k such that Sum_{j=1..k} composite(j)^composite(j) is prime, where composite(j) is the j-th composite number.
 * @author Georg Fischer
 */
public class A308610 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308610() {
    super(1, 1, new PartialSumSequence(new SimpleTransformSequence(new A002808(), c -> c.pow(c))), t -> t.bigIntegerValue().isProbablePrime(80));
  }
}
