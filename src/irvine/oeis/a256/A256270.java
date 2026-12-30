package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A256270 a(1) = 1; for n &gt; 1, a(n) is the smallest positive integer not already in the sequence such that a(1)^2 + a(2)^2 + ... + a(n)^2 is prime.
 * @author Gregory Morse
 */
public class A256270 extends MexSequence {

  /** Construct the sequence. */
  public A256270() {
    this(new Z[] {Z.ONE});
  }

  private A256270(final Z[] sum) {
    super(1, (s, n) -> {
      final Z k = s.mex(t -> sum[0].add(t.square()).isPrime());
      sum[0] = sum[0].add(k.square());
      return k;
    }, "1");
  }
}
