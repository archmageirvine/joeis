package irvine.oeis.a235;

import irvine.math.z.Z;

/**
 * A235487 Self-inverse and multiplicative permutation of integers: For n &lt; 7, a(n)=n, a(7)=8 and a(8)=7, a(p_i) = p_{a(i)} for primes with index i &lt;&gt; 4, and for composites &gt; 8, a(u*v) = a(u) * a(v).
 * @author Gregory Morse
 */
public class A235487 extends A235200 {

  /** Construct the sequence. */
  public A235487() {
    super(Z.SEVEN, 1, Z.TWO, 3, 0);
  }
}
