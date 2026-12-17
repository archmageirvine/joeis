package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A242810 a(n) is the smallest n-digit number whose truncation after its first k digits is divisible by the k-th Lucas number (A000032(n)) for k = 1..n.
 * @author Georg Fischer
 */
public class A242810 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A242810() {
    super(Functions.LUCAS::z, Mode.MIN);
  }
}
