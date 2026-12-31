package irvine.oeis.a235;

import irvine.math.z.Z;

/**
 * A235489 Self-inverse and multiplicative permutation of integers: For n &lt; 8, a(n) = n, a(8)=9 and a(9)=8, a(p_i) = p_{a(i)} for primes with index i, and for composites &gt; 9, a(u*v) = a(u) * a(v).
 * @author Gregory Morse
 */
public class A235489 extends A235200 {

  /** Construct the sequence. */
  public A235489() {
    super(Z.TWO, 3, Z.THREE, 2, 0);
  }
}
