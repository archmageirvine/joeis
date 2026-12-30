package irvine.oeis.a362;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A362136 First differences of A362135.
 * @author Gregory Morse
 */
public class A362136 extends DifferenceSequence {

  /** Construct the sequence. */
  public A362136() {
    super(1, new PrependSequence(0, new A362135(), 0));
  }
}
