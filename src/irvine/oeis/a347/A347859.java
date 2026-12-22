package irvine.oeis.a347;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347859 a(n) = n/2 if n/2 is a prime, else 3(n-1)/2 if (n-1)/2 is prime, else n.
 * @author Gregory Morse
 */
public class A347859 extends LambdaSequence {

  /** Construct the sequence. */
  public A347859() {
    super(0, n ->
      (Z.valueOf(n).mod(Z.TWO).equals(Z.ZERO) && new Q(n, 2).floor().isProbablePrime()) ? new Q(n,
        2).floor() : ((Z.valueOf(n).subtract(1).mod(Z.TWO).equals(Z.ZERO) && new Q(Z.valueOf(n)
        .subtract(1), 2).floor().isProbablePrime()) ? new Q(Z.valueOf(n).subtract(1).multiply(3),
        2).floor() : Z.valueOf(n)));
  }
}
