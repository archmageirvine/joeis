package irvine.oeis.a379;

import irvine.oeis.FilterSequence;
import irvine.oeis.recur.KSumUlam;

/**
 * A379828 Ulam numbers that are oblong (or promic) numbers.
 * @author Gregory Morse
 */
public class A379828 extends FilterSequence {

  /** Construct the sequence. */
  public A379828() {
    super(1, new KSumUlam(2), n -> n.multiply(4).add(1).isSquare());
  }
}
