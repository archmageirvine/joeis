package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A225614 The smallest n-digit number whose first k digits are divisible by the k-th prime for k = 1..n.
 * @author Georg Fischer
 */
public class A225614 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A225614() {
    super(Functions.PRIME::z, Mode.MIN);
  }
}
