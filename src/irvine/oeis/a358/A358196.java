package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A358196 Numbers k such that 5^k and 8^k have the same leading digit.
 * @author Gregory Morse
 */
public class A358196 extends FilterSequence {

  /** Construct the sequence. */
  public A358196() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(Z.valueOf(5).pow(n).toString().charAt(0) - '0').equals(Z.valueOf(Z.valueOf(8)
        .pow(n).toString().charAt(0) - '0')));
  }
}
