package irvine.oeis.a082;

/**
 * A082561 a(1)=1, a(n)=3*a(n-1) if n is not a multiple of 3, or a(n)=a(n/3)+1 if n is a multiple of 3.
 * @author Georg Fischer, Gregory Morse
 */
public class A082561 extends A082560 {

  /** Construct the sequence. */
  public A082561() {
    super(3);
  }
}
