package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A375793 Numbers m such that 2^m == 2 (mod m-th triangular number).
 * @author Gregory Morse
 */
public class A375793 extends FilterSequence {

  /** Construct the sequence. */
  public A375793() {
    super(1, new A000027(), n -> Z.TWO.modPow(n, Functions.TRIANGULAR.z(n)).equals(Z.TWO.mod(Functions.TRIANGULAR.z(n))));
  }
}
