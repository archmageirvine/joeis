package irvine.oeis.a120;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A120563 Prime numbers of the form Product_{k=1..m} prime(k)^k + 1.
 * @author Georg Fischer
 */
public class A120563 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A120563() {
    super(new SimpleTransformSequence(new PartialProductSequence(1, new SimpleTransformSequence(new A000040(), (n, p) -> p.pow(n))), k -> k.add(1)));
  }
}
