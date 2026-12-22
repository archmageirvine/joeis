package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a276.A276625;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277098 Finitary primes. Primes of finitary index.
 * @author Gregory Morse
 */
public class A277098 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277098() {
    super(1, DirectSequence.create(new A000040()), new A276625());
  }
}
