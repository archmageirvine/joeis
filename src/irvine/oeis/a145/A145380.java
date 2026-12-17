package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a005.A005188;

/**
 * A145380 Prime narcissistic (or Armstrong) numbers.
 * @author Georg Fischer
 */
public class A145380 extends FiniteSequence {

  /** Construct the sequence. */
  public A145380() {
    super(1, FINITE, new Z[0]);
    for (final Z n : new A005188().getInitTerms()) {
      if (n.isProbablePrime()) {
        add(n);
      }
    }
  }
}
