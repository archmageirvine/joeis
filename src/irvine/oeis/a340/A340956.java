package irvine.oeis.a340;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A340956 Integers n such that s(n^2) = s(n)*(s(n)+1)/2, where s(n) is the sum of binary digits of n (A000120).
 * @author Gregory Morse
 */
public class A340956 extends FilterSequence {

  /** Construct the sequence. */
  public A340956() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      new Q(Z.valueOf(n.square().toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count())).equals(new Q(Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count()).add(1).multiply(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count()), 2)));
  }
}
