package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.a001.A001358;
import irvine.oeis.closure.DistinctAdditiveClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371454 Numbers whose binary indices are all semiprimes.
 * @author Gregory Morse
 */
public class A371454 extends DistinctAdditiveClosureSequence {

  /** Construct the sequence. */
  public A371454() {
    super(1, new SimpleTransformSequence(1, new A001358(), k -> Z.ONE.shiftLeft(k.intValueExact() - 1)));
    super.next(); // Omit the empty subset.
  }
}
