package irvine.oeis.a323;

import irvine.oeis.PairSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a051.A051037;

/**
 * A323048 Sums of no more than two 5-smooth numbers.
 * @author Gregory Morse
 */
public class A323048 extends PrependSequence {

  /** Construct the sequence. */
  public A323048() {
    super(1, new UnionSequence(new A051037(), new PairSumSequence(new A051037())), 0);
  }
}
