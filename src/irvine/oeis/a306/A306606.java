package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A306606 Number of ways to write n as w^2 + T(x)^2 + Pen(y)^2 + 2*Pen(z)^2, where w,x,y,z are integers with w &gt; 0 and x &gt;= 0, and T(m) = m*(m+1)/2 and Pen(m) = m*(3m-1)/2.
 * @author Gregory Morse
 */
public class A306606 extends SumRepresentationSequence {

  private static final A001318 PENTAGONAL = new A001318();

  /** Construct the sequence. */
  public A306606() {
    super(1,
      k -> k.add(1).square(),
      k -> Functions.TRIANGULAR.z(k).square(),
      k -> PENTAGONAL.a(k).square(),
      k -> PENTAGONAL.a(k).square().multiply2());
  }
}
