package irvine.oeis.a367;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a049.A049826;

/**
 * A367954 Total number of steps of Euclid's GCD algorithm to calculate gcd(x,y) for all pairs x,y in the range 1 &lt;= x &lt; y &lt;= n.
 * @author Gregory Morse
 */
public class A367954 extends LambdaSequence {

  /** Construct the sequence. */
  public A367954() {
    this(DirectSequence.create(new A000217()), DirectSequence.forceCreate(1, new A049826()));
  }

  private A367954(final DirectSequence a000217, final DirectSequence a049826) {
    super(1, n ->
      a000217.a(Z.valueOf(n).subtract(1)).add(Integers.SINGLETON.sum(1, n, i -> a049826.a(Z.valueOf(i)))));
  }
}
