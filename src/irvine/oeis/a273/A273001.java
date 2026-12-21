package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A273001 Number of permutations of [n] whose cycle lengths are Fibonacci numbers.
 * @author Gregory Morse
 */
public class A273001 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A273001() {
    super(new LambdaSequence(1, k -> Predicates.FIBONACCI.is(k) ? Functions.FACTORIAL.z(k - 1) : Z.ZERO));
  }
}
