package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.InverseSequence;
import irvine.oeis.LambdaSequence;

/**
 * A277711 a(n) = position of the first occurrence of n in A264977.
 * @author Gregory Morse
 */
public class A277711 extends InverseSequence {

  /** Construct the sequence. */
  public A277711() {
    super(0, 0, new LambdaSequence(0, n -> Z.valueOf(A277710.value(n))));
  }
}
