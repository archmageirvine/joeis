package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331594 Number of prime factors (with multiplicity) of A331598(n), where A331598(n) = A122111(n) / gcd(A122111(n),A241909(n)).
 * @author Gregory Morse
 */
public class A331594 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331594() {
    super(1, new A331598(), v -> Functions.BIG_OMEGA.z(v));
  }
}
