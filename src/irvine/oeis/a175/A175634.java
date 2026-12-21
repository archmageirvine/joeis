package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175634 Chen semiprimes: semiprimes m such that m+4 is either a prime or a semiprime.
 * @author Gregory Morse
 */
public class A175634 extends FilterSequence {

  /** Construct the sequence. */
  public A175634() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && (Functions.BIG_OMEGA.z(n.add(4))
        .compareTo(Z.valueOf(3)) < 0));
  }
}
