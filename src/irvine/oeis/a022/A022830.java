package irvine.oeis.a022;

/**
 * A022830 a(n) = -[ n/2 ] + a([ n/2 ]) + a([ n/3 ]) + . . . + a([ n/n ]).
 * @author Sean A. Irvine, Gregory Morse
 */
public class A022830 extends A022826 {

  /** Construct the sequence. */
  public A022830() {
    super(false);
  }
}
