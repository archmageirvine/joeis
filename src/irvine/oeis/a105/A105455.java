package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A105455 Numbers k such that k*prime(k)+(k+1)*prime(k+1)+(k+2)*prime(k+2) is prime.
 * @author Gregory Morse
 */
public class A105455 extends FilterSequence {

  /** Construct the sequence. */
  public A105455() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(Functions.PRIME.z(n)).add(n.add(1).multiply(Functions.PRIME.z(n.add(1)))).add(n.add(2)
        .multiply(Functions.PRIME.z(n.add(2)))).isProbablePrime());
  }
}
