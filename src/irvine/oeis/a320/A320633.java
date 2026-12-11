package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.closure.PrimeMultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A320633 Composite numbers whose prime indices are also composite.
 * @author Gregory Morse
 */
public class A320633 extends FilterSequence {

  /** Construct the sequence. */
  public A320633() {
    super(1, new PrimeMultiplicativeClosureSequence(1, new SimpleTransformSequence(new A002808(), Functions.PRIME::z)),
      COMPOSITE);
  }
}
