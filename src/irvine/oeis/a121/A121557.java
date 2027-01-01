package irvine.oeis.a121;

import java.math.BigInteger;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000009;

/**
 * A121557 Numbers n such that n + partition number of n is prime.
 * @author Gregory Morse
 */
public class A121557 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A121557() {
    super(1, 1, new A000009().skip(), (n, v) -> new BigInteger(v.add(n).toString()).isProbablePrime(40));
  }
}
