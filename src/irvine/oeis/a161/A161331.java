package irvine.oeis.a161;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A161331 First differences of A161330.
 * @author Gregory Morse
 */
public class A161331 extends DifferenceSequence {

  /** Construct the sequence. */
  public A161331() {
    super(0, new PrependSequence(new A161330(), 0));
  }
}
