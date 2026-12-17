package irvine.oeis.a003;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A003510 An equivalence relation on permutations.
 * @author Sean A. Irvine
 */
public class A003510 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A003510() {
    super(new LambdaSequence(1, n -> Functions.FACTORIAL.z(n - 1).divide(Functions.PHI.z(n))));
  }
}
