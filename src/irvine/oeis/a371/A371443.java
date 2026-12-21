package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.closure.DistinctAdditiveClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A371443 Numbers whose binary indices are nonprime numbers.
 * @author Gregory Morse
 */
public class A371443 extends DistinctAdditiveClosureSequence {

  /** Construct the sequence. */
  public A371443() {
    super(1, new SimpleTransformSequence(1, new A018252(), k -> Z.ONE.shiftLeft(k.intValueExact() - 1)));
    super.next(); // Omit the empty subset.
  }
}
