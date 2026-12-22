package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A248499 Numbers m that are coprime to A059995(m): floor(m/10).
 * @author Gregory Morse
 */
public class A248499 extends FilterSequence {

  /** Construct the sequence. */
  public A248499() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.GCD.z(n, new Q(n, 10).floor()).equals(Z.valueOf(1)));
  }
}
