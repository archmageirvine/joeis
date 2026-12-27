package irvine.oeis.a230;

/**
 * A230426 a(n)=0 if n is in the infinite trunk of factorial beanstalk (in A219666), otherwise the number of terminal nodes (leaves) in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A230426 extends A230425 {

  /** Construct the sequence. */
  public A230426() {
    super(Statistic.LEAVES);
  }
}
