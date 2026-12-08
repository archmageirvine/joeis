package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.oeis.a336.A336957;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A337008 Product of distinct primes dividing both b(n) and b(n+1), where b(n) = A336957(n).
 * @author Gregory Morse
 */
public class A337008 extends PairTransformSequence {

  /** Construct the sequence. */
  public A337008() {
    super(1, new A336957(), new A336957().skip(1), (n, u, v) -> Functions.RAD.z(u.gcd(v)));
  }
}
