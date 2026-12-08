package irvine.oeis.a221;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a220.A220514;

/**
 * A221528 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A220514.
 * @author Gregory Morse
 */
public class A221528 extends DifferenceSequence {

  /** Construct the sequence. */
  public A221528() {
    super(0, new PrependSequence(new A220514(), 0));
  }
}
