package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.a074.A074753;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A216200 Number of disjoint trees that appear while iterating the sum of divisors function up to n.
 * @author Gregory Morse
 */
public class A216200 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A216200() {
    super(1, new A074753().skip(1), (n, t) -> Z.valueOf(n).add(1).subtract(t));
  }
}
