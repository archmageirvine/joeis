package irvine.oeis.a322;

/**
 * A322992 a(n) = A289272(1+(2*A289271(n))).
 * @author Gregory Morse
 */
public class A322992 extends A322990 {

  /** Construct the sequence. */
  public A322992() {
    super(n -> n.multiply2().add(1));
  }
}
