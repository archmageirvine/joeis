package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A284094 Indices k such that scalar product (p,q,r).(s,t,u) = p*s+q*t+r*u is prime, where (p,q,r,s,t,u) are 6 consecutive primes starting with p=prime(k).
 * @author Gregory Morse
 */
public class A284094 extends FilterSequence {

  /** Construct the sequence. */
  public A284094() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(Functions.PRIME.z(n.add(3))).add(Functions.PRIME.z(n.add(1))
        .multiply(Functions.PRIME.z(n.add(4)))).add(Functions.PRIME.z(n.add(2))
        .multiply(Functions.PRIME.z(n.add(5)))).isProbablePrime());
  }
}
