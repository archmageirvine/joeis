package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007918;

/**
 * A138751 a(n) = nextprime( p(n)/2 if p(n)=2 (mod 3), 2p(n) else ) = A007918( A138750( A000040( n ))).
 * @author Gregory Morse
 */
public class A138751 extends LambdaSequence {

  /** Construct the sequence. */
  public A138751() {
    this(DirectSequence.create(new A000040()), DirectSequence.forceCreate(0, new A007918()), DirectSequence.forceCreate(0, new A138750()));
  }

  private A138751(final DirectSequence a000040, final DirectSequence a007918, final DirectSequence a138750) {
    super(1, n -> a007918.a(a138750.a(a000040.a(Z.valueOf(n)))));
  }
}
