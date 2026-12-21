package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260265 Numbers n such that prime(n) + prime(n+4) + prime(n+5) + prime(n+7) + prime(n+8) = prime(n+1) + prime(n+2) + prime(n+3) + prime(n+6) + prime(n+9).
 * @author Gregory Morse
 */
public class A260265 extends FilterSequence {

  /** Construct the sequence. */
  public A260265() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(Functions.PRIME.z(n.add(4))).add(Functions.PRIME.z(n.add(5)))
        .add(Functions.PRIME.z(n.add(7))).add(Functions.PRIME.z(n.add(8))).equals(Functions.PRIME.z(n
        .add(1)).add(Functions.PRIME.z(n.add(2))).add(Functions.PRIME.z(n.add(3)))
        .add(Functions.PRIME.z(n.add(6))).add(Functions.PRIME.z(n.add(9)))));
  }
}
