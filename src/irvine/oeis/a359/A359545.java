package irvine.oeis.a359;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a099.A099308;

/**
 * A359545 Numbers that eventually reach zero when iterated with the arithmetic derivative (i.e., are in A099308), but some of their proper divisors will never reach it.
 * @author Gregory Morse
 */
public class A359545 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A359545() {
    super(1, new A099308().skip(1), new A359544());
  }
}
