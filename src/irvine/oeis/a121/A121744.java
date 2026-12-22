package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A121744 Numbers n such that (1 + Sum[Prime[k],{k,1,n}]) = (1 + A007504[n]) divides primorial number p(n)# = Product[Prime[k],{k,1,n}] = A002110[n].
 * @author Gregory Morse
 */
public class A121744 extends FilterSequence {

  /** Construct the sequence. */
  public A121744() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Integers.SINGLETON.sum(1, n.longValueExact(), k -> Functions.PRIME.z(k)).add(1),
        Integers.SINGLETON.product(1, n.longValueExact(),
        k -> Functions.PRIME.z(k))).num().equals(Z.valueOf(1)));
  }
}
