package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A125639 Doubly abundant numbers - numbers k such that k and s(k) are abundant, where s() is A001065.
 * @author Gregory Morse
 */
public class A125639 extends FilterSequence {

  /** Construct the sequence. */
  public A125639() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, n).subtract(n).compareTo(n) > 0) && (Functions.SIGMA.z(1, Functions.SIGMA.z(1,
        n).subtract(n)).subtract(Functions.SIGMA.z(1, n).subtract(n)).compareTo(Functions.SIGMA.z(1, n)
        .subtract(n)) > 0));
  }
}
