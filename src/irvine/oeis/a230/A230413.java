package irvine.oeis.a230;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A230413 a(0)=0 and from then on, the partial sums of A230412 summed from the term a(1) onward.
 * @author Gregory Morse
 */
public class A230413 extends PrependSequence {

  /** Construct the sequence. */
  public A230413() {
    super(0, new PartialSumSequence(1, new A230412().skip()), 0L);
  }
}
