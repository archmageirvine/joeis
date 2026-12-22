package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A391330 Odd semiprimes that are not multiples of 3; Semiprimes congruent to 1 or 5 mod 6.
 * @author Gregory Morse
 */
public class A391330 extends FilterSequence {

  /** Construct the sequence. */
  public A391330() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && (!n.mod(Z.valueOf(2)).equals(Z.valueOf(0))) && (!n
        .mod(Z.valueOf(3)).equals(Z.valueOf(0))));
  }
}
