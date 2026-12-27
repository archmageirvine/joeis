package irvine.oeis.a366;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A366912 Partial sums of A366911: a(1) = 0, and for n &gt; 0, a(n+1) = a(n) + A366911(n).
 * @author Gregory Morse
 */
public class A366912 extends PartialSumSequence {

  /** Construct the sequence. */
  public A366912() {
    super(1, new PrependSequence(new A366911(), 0));
  }
}
