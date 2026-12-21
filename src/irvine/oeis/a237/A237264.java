package irvine.oeis.a237;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a010.A010051;

/**
 * A237264 Number of partitions of 3n into 3 parts with largest part prime.
 * @author Gregory Morse
 */
public class A237264 extends LambdaSequence {

  /** Construct the sequence. */
  public A237264() {
    this(DirectSequence.create(new A010051()));
  }

  private A237264(final DirectSequence a010051) {
    super(1, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(2).longValueExact(),
        j -> Integers.SINGLETON.sum(Z.valueOf(n).add(1).add(new Q(j, 2).floor()).subtract(new Q(1,
        Z.valueOf(j).add(1)).floor()).longValueExact(), Z.valueOf(j).add(1).multiply(2)
        .add(n).longValueExact(), i -> a010051.a(Z.valueOf(i)))));
  }
}
