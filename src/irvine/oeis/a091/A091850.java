package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A091850 a(1) = 1; a(n) is the smallest positive integer not already in the sequence such that Sum_{k=1..n} k*a(k) is a prime.
 * @author Gregory Morse
 */
public class A091850 extends MexSequence {

  /** Construct the sequence. */
  public A091850() {
    this(new Z[] {Z.ONE});
  }

  private A091850(final Z[] sum) {
    super(1, (s, n) -> {
      final Z k = s.mex(t -> sum[0].add(t.multiply(n)).isPrime());
      sum[0] = sum[0].add(k.multiply(n));
      return k;
    }, "1");
  }
}
