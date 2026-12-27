package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a276.A276089;
import irvine.oeis.a276.A276091;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275959 Sum of distinct terms of A002674: a(0) = 0, a(2n) = A255411(A153880(a(n))), a(2n+1) = 1+A255411(A153880(a(n))).
 * @author Gregory Morse
 */
public class A275959 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275959() {
    super(0, new A276091(), DirectSequence.create(new A276089())::a);
  }
}
