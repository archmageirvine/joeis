package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.a002.A002808;
import irvine.oeis.closure.DistinctAdditiveClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371444 Numbers whose binary indices are composite numbers.
 * @author Gregory Morse
 */
public class A371444 extends DistinctAdditiveClosureSequence {

  /** Construct the sequence. */
  public A371444() {
    super(1, new SimpleTransformSequence(1, new A002808(), k -> Z.ONE.shiftLeft(k.intValueExact() - 1)));
    super.next(); // Omit the empty subset.
  }
}
